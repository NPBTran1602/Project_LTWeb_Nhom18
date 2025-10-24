package com.uteexpress.dto.accountant;

import com.uteexpress.entity.FinancialReport;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FinancialReportDetailDto {
    // Report basic info
    private Long id;
    private String reportName;
    private FinancialReport.ReportType reportType;
    private LocalDate reportDate;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal totalRevenue;
    private BigDecimal totalExpenses;
    private BigDecimal netProfit;
    private BigDecimal shippingRevenue;
    private BigDecimal commissionExpenses;
    private BigDecimal operationalExpenses;
    private Integer totalOrders;
    private LocalDateTime createdAt;
    
    // Detailed transactions
    private List<OrderDetailDto> orders;
    private List<PaymentDetailDto> payments;
    private List<CommissionDto> commissions;
    
    // Inner DTOs
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class OrderDetailDto {
        private Long id;
        private String orderCode;
        private String senderName;
        private String recipientName;
        private BigDecimal shipmentFee;
        private BigDecimal codAmount;
        private BigDecimal totalAmount;
        private String status;
        private String serviceType;
        private LocalDateTime createdAt;
    }
    
    @Data
    @NoArgsConstructor
    @AllArgsConstructor
    @Builder
    public static class PaymentDetailDto {
        private Long id;
        private String orderCode;
        private BigDecimal amount;
        private String paymentMethod;
        private String status;
        private String transactionId;
        private LocalDateTime createdAt;
    }
}

