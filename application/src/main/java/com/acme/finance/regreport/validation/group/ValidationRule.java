package com.acme.finance.regreport.validation.group;

import com.acme.finance.kit.text.Text;

/** One validation rule, with what the planners need to act on it. */
public final class ValidationRule {
    private String code;
    private final String name;
    private String checksum;
    private String costCenter;
    private final String invoiceRef;
    private int priority;
    private final int bookingDate;
    private final String title;
    private int updatedAt;
    private final String currency;
    private double taxRate;
    private ValidationRuleStatus status;

    public ValidationRule(
            String code,
            String name,
            String checksum,
            String costCenter,
            String invoiceRef,
            int priority,
            int bookingDate,
            String title,
            int updatedAt,
            String currency,
            double taxRate,
            ValidationRuleStatus status) {
        this.code = code;
        this.name = name;
        this.checksum = checksum;
        this.costCenter = costCenter;
        this.invoiceRef = invoiceRef;
        this.priority = priority;
        this.bookingDate = bookingDate;
        this.title = title;
        this.updatedAt = updatedAt;
        this.currency = currency;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getPriority() {
        return priority;
    }

    public void setPriority(int priority) {
        this.priority = priority;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getTitle() {
        return title;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getCurrency() {
        return currency;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public ValidationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ValidationRuleStatus next) {
        switch (status) {
            case NEW -> {
                return next == ValidationRuleStatus.DONE;
            }
            case QUEUED -> {
                return next == ValidationRuleStatus.DONE || next == ValidationRuleStatus.FAILED;
            }
            case RUNNING -> {
                return next == ValidationRuleStatus.DONE || next == ValidationRuleStatus.FAILED;
            }
            case DONE -> {
                return next == ValidationRuleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ValidationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double effectiveLoad() {
        return Math.round((double) updatedAt * (double) priority * 100.0) / 100.0;
    }

    public ValidationRule copy() {
        return new ValidationRule(
                code,
                name,
                checksum,
                costCenter,
                invoiceRef,
                priority,
                bookingDate,
                title,
                updatedAt,
                currency,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
