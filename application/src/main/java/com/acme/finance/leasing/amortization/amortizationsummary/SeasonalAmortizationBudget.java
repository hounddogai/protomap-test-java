package com.acme.finance.leasing.amortization.amortizationsummary;

import com.acme.finance.kit.text.Text;

/** A seasonal amortization budget as the amortization team keeps it. */
public final class SeasonalAmortizationBudget {
    private String code;
    private final String title;
    private double approvalLimit;
    private final String invoiceRef;
    private int graceDays;
    private final String contactEmail;
    private final String name;
    private SeasonalAmortizationBudgetStatus status;

    public SeasonalAmortizationBudget(
            String code,
            String title,
            double approvalLimit,
            String invoiceRef,
            int graceDays,
            String contactEmail,
            String name,
            SeasonalAmortizationBudgetStatus status) {
        this.code = code;
        this.title = title;
        this.approvalLimit = approvalLimit;
        this.invoiceRef = invoiceRef;
        this.graceDays = graceDays;
        this.contactEmail = contactEmail;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getName() {
        return name;
    }

    public SeasonalAmortizationBudgetStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalAmortizationBudgetStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalAmortizationBudgetStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == SeasonalAmortizationBudgetStatus.ACTIVE || next == SeasonalAmortizationBudgetStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == SeasonalAmortizationBudgetStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalAmortizationBudgetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal amortization budget %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netVolume() {
        return Math.round((approvalLimit + (double) graceDays) * 100.0) / 100.0;
    }

    public SeasonalAmortizationBudget copy() {
        return new SeasonalAmortizationBudget(
                code,
                title,
                approvalLimit,
                invoiceRef,
                graceDays,
                contactEmail,
                name,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
