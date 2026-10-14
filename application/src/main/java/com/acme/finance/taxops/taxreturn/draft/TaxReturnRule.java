package com.acme.finance.taxops.taxreturn.draft;

import com.acme.finance.kit.text.Text;

/** A tax return rule as the tax return team keeps it. */
public final class TaxReturnRule {
    private String code;
    private String label;
    private final int batchSize;
    private int version;
    private String channel;
    private TaxReturnRuleStatus status;

    public TaxReturnRule(
            String code,
            String label,
            int batchSize,
            int version,
            String channel,
            TaxReturnRuleStatus status) {
        this.code = code;
        this.label = label;
        this.batchSize = batchSize;
        this.version = version;
        this.channel = channel;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public TaxReturnRuleStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnRuleStatus status) {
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

    public boolean canMoveTo(TaxReturnRuleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TaxReturnRuleStatus.RUNNING || next == TaxReturnRuleStatus.FAILED;
            }
            case RUNNING -> {
                return next == TaxReturnRuleStatus.FAILED;
            }
            case DONE -> {
                return next == TaxReturnRuleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "tax return rule", code);
    }

    public double weightedVolume() {
        return Math.round(((double) batchSize - (double) version) * 100.0) / 100.0;
    }

    public TaxReturnRule copy() {
        return new TaxReturnRule(code, label, batchSize, version, channel, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
