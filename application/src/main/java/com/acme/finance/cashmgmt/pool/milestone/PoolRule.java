package com.acme.finance.cashmgmt.pool.milestone;

import com.acme.finance.kit.text.Text;

/** A pool rule. Its code is unique within a tenant. */
public final class PoolRule {
    private String code;
    private final String label;
    private String channel;
    private final String ledgerCode;
    private double minimum;
    private PoolRuleStatus status;

    public PoolRule(
            String code,
            String label,
            String channel,
            String ledgerCode,
            double minimum,
            PoolRuleStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.ledgerCode = ledgerCode;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public PoolRuleStatus getStatus() {
        return status;
    }

    public void setStatus(PoolRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PoolRuleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == PoolRuleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PoolRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pool rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pool rule", code);
    }

    public double measuredValue() {
        return minimum;
    }

    public PoolRule copy() {
        return new PoolRule(code, label, channel, ledgerCode, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
