package com.acme.finance.spendctl.approvalchain.forecast;

import com.acme.finance.kit.text.Text;

/** One approval chain forecast, with what the planners need to act on it. */
public final class ApprovalChainForecast {
    private final String code;
    private final String title;
    private final double maximum;
    private final double approvalLimit;
    private final double fxRate;
    private int version;
    private final double rate;
    private ApprovalChainForecastStatus status;

    public ApprovalChainForecast(
            String code,
            String title,
            double maximum,
            double approvalLimit,
            double fxRate,
            int version,
            double rate,
            ApprovalChainForecastStatus status) {
        this.code = code;
        this.title = title;
        this.maximum = maximum;
        this.approvalLimit = approvalLimit;
        this.fxRate = fxRate;
        this.version = version;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getMaximum() {
        return maximum;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRate() {
        return rate;
    }

    public ApprovalChainForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainForecastStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ApprovalChainForecastStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ApprovalChainForecastStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == ApprovalChainForecastStatus.IN_PROGRESS || next == ApprovalChainForecastStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ApprovalChainForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "approval chain forecast", code);
    }

    public double adjustedVolume() {
        return Math.round((maximum + rate) * 100.0) / 100.0;
    }

    public ApprovalChainForecast copy() {
        return new ApprovalChainForecast(code, title, maximum, approvalLimit, fxRate, version, rate, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
