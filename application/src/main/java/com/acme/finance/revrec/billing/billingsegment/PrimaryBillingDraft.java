package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.kit.text.Text;

/** A primary billing draft as the billing team keeps it. */
public final class PrimaryBillingDraft {
    private String code;
    private String title;
    private int batchSize;
    private final String glAccount;
    private final int windowDays;
    private double ceiling;
    private final double interestRate;
    private final double exposure;
    private PrimaryBillingDraftStatus status;

    public PrimaryBillingDraft(
            String code,
            String title,
            int batchSize,
            String glAccount,
            int windowDays,
            double ceiling,
            double interestRate,
            double exposure,
            PrimaryBillingDraftStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.glAccount = glAccount;
        this.windowDays = windowDays;
        this.ceiling = ceiling;
        this.interestRate = interestRate;
        this.exposure = exposure;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public double getExposure() {
        return exposure;
    }

    public PrimaryBillingDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryBillingDraftStatus status) {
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

    public boolean canMoveTo(PrimaryBillingDraftStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == PrimaryBillingDraftStatus.ACTIVE;
            }
            case PENDING -> {
                return next == PrimaryBillingDraftStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == PrimaryBillingDraftStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryBillingDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary billing draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "primary billing draft", code);
    }

    public double projectedTotal() {
        return Math.round((ceiling + interestRate) * 100.0) / 100.0;
    }

    public PrimaryBillingDraft copy() {
        return new PrimaryBillingDraft(
                code,
                title,
                batchSize,
                glAccount,
                windowDays,
                ceiling,
                interestRate,
                exposure,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
