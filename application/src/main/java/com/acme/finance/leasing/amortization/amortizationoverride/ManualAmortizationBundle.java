package com.acme.finance.leasing.amortization.amortizationoverride;

import com.acme.finance.kit.text.Text;

/** A manual amortization bundle as the amortization team keeps it. */
public final class ManualAmortizationBundle {
    private final String code;
    private final String title;
    private int expiresAt;
    private final String invoiceRef;
    private final int tenorDays;
    private final String country;
    private final String summary;
    private final String phone;
    private final double approvalLimit;
    private final int updatedAt;
    private final double interestRate;
    private ManualAmortizationBundleStatus status;

    public ManualAmortizationBundle(
            String code,
            String title,
            int expiresAt,
            String invoiceRef,
            int tenorDays,
            String country,
            String summary,
            String phone,
            double approvalLimit,
            int updatedAt,
            double interestRate,
            ManualAmortizationBundleStatus status) {
        this.code = code;
        this.title = title;
        this.expiresAt = expiresAt;
        this.invoiceRef = invoiceRef;
        this.tenorDays = tenorDays;
        this.country = country;
        this.summary = summary;
        this.phone = phone;
        this.approvalLimit = approvalLimit;
        this.updatedAt = updatedAt;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCountry() {
        return country;
    }

    public String getSummary() {
        return summary;
    }

    public String getPhone() {
        return phone;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public ManualAmortizationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(ManualAmortizationBundleStatus status) {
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

    public boolean canMoveTo(ManualAmortizationBundleStatus next) {
        switch (status) {
            case NEW -> {
                return next == ManualAmortizationBundleStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualAmortizationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual amortization bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "manual amortization bundle", code);
    }

    public double netExposure() {
        return Math.round(((double) tenorDays - (double) updatedAt) * 100.0) / 100.0;
    }

    public ManualAmortizationBundle copy() {
        return new ManualAmortizationBundle(
                code,
                title,
                expiresAt,
                invoiceRef,
                tenorDays,
                country,
                summary,
                phone,
                approvalLimit,
                updatedAt,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
