package com.acme.finance.investor.commitment.audit;

import com.acme.finance.kit.text.Text;

/** The record of a default commitment audit and its current status. */
public final class DefaultCommitmentAudit {
    private String code;
    private String name;
    private final double exposure;
    private String channel;
    private final int valueDate;
    private String currency;
    private DefaultCommitmentAuditStatus status;

    public DefaultCommitmentAudit(
            String code,
            String name,
            double exposure,
            String channel,
            int valueDate,
            String currency,
            DefaultCommitmentAuditStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.channel = channel;
        this.valueDate = valueDate;
        this.currency = currency;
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

    public void setName(String name) {
        this.name = name;
    }

    public double getExposure() {
        return exposure;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public DefaultCommitmentAuditStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultCommitmentAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(DefaultCommitmentAuditStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == DefaultCommitmentAuditStatus.RESOLVED || next == DefaultCommitmentAuditStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == DefaultCommitmentAuditStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DefaultCommitmentAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default commitment audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "default commitment audit", code);
    }

    public double projectedExposure() {
        return Math.round(exposure * (double) valueDate * 100.0) / 100.0;
    }

    public DefaultCommitmentAudit copy() {
        return new DefaultCommitmentAudit(code, name, exposure, channel, valueDate, currency, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
