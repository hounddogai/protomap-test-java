package com.acme.finance.spendctl.approvalchain.quota;

import com.acme.finance.kit.text.Text;

/** One approval chain quota, with what the planners need to act on it. */
public final class ApprovalChainQuota {
    private String code;
    private String title;
    private String counterparty;
    private final String currency;
    private final double rate;
    private double ratio;
    private final String country;
    private ApprovalChainQuotaStatus status;

    public ApprovalChainQuota(
            String code,
            String title,
            String counterparty,
            String currency,
            double rate,
            double ratio,
            String country,
            ApprovalChainQuotaStatus status) {
        this.code = code;
        this.title = title;
        this.counterparty = counterparty;
        this.currency = currency;
        this.rate = rate;
        this.ratio = ratio;
        this.country = country;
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

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public String getCurrency() {
        return currency;
    }

    public double getRate() {
        return rate;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getCountry() {
        return country;
    }

    public ApprovalChainQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainQuotaStatus status) {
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

    public boolean canMoveTo(ApprovalChainQuotaStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ApprovalChainQuotaStatus.DONE;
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

    public void moveTo(ApprovalChainQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double effectiveVolume() {
        return Math.round((rate - ratio) * 100.0) / 100.0;
    }

    public ApprovalChainQuota copy() {
        return new ApprovalChainQuota(code, title, counterparty, currency, rate, ratio, country, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
