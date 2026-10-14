package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.text.Text;

/** One renewal variance, with what the planners need to act on it. */
public final class RenewalVariance {
    private final String code;
    private final String title;
    private final String summary;
    private final double budget;
    private final String timezone;
    private final double fxRate;
    private final double cost;
    private final String invoiceRef;
    private final boolean archived;
    private final String channel;
    private final String fiscalPeriod;
    private RenewalVarianceStatus status;

    public RenewalVariance(
            String code,
            String title,
            String summary,
            double budget,
            String timezone,
            double fxRate,
            double cost,
            String invoiceRef,
            boolean archived,
            String channel,
            String fiscalPeriod,
            RenewalVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.budget = budget;
        this.timezone = timezone;
        this.fxRate = fxRate;
        this.cost = cost;
        this.invoiceRef = invoiceRef;
        this.archived = archived;
        this.channel = channel;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getSummary() {
        return summary;
    }

    public double getBudget() {
        return budget;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getCost() {
        return cost;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getChannel() {
        return channel;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public RenewalVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalVarianceStatus status) {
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

    public boolean canMoveTo(RenewalVarianceStatus next) {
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
                    case ACTIVE -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == RenewalVarianceStatus.CLOSED;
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

    public void moveTo(RenewalVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round((fxRate - budget) * 100.0) / 100.0;
    }

    public RenewalVariance copy() {
        return new RenewalVariance(
                code,
                title,
                summary,
                budget,
                timezone,
                fxRate,
                cost,
                invoiceRef,
                archived,
                channel,
                fiscalPeriod,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
