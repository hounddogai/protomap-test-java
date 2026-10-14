package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.text.Text;

/** A liquidity summary as the liquidity team keeps it. */
public final class LiquiditySummary {
    private String code;
    private String title;
    private int revision;
    private int version;
    private double ceiling;
    private final double amount;
    private final double interestRate;
    private final String externalRef;
    private final String country;
    private final double approvalLimit;
    private LiquiditySummaryStatus status;

    public LiquiditySummary(
            String code,
            String title,
            int revision,
            int version,
            double ceiling,
            double amount,
            double interestRate,
            String externalRef,
            String country,
            double approvalLimit,
            LiquiditySummaryStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.version = version;
        this.ceiling = ceiling;
        this.amount = amount;
        this.interestRate = interestRate;
        this.externalRef = externalRef;
        this.country = country;
        this.approvalLimit = approvalLimit;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public double getAmount() {
        return amount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getCountry() {
        return country;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public LiquiditySummaryStatus getStatus() {
        return status;
    }

    public void setStatus(LiquiditySummaryStatus status) {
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

    public boolean canMoveTo(LiquiditySummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == LiquiditySummaryStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == LiquiditySummaryStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LiquiditySummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round((amount + interestRate) * 100.0) / 100.0;
    }

    public LiquiditySummary copy() {
        return new LiquiditySummary(
                code,
                title,
                revision,
                version,
                ceiling,
                amount,
                interestRate,
                externalRef,
                country,
                approvalLimit,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
