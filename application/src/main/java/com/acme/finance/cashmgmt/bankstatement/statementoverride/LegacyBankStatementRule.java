package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A legacy bank statement rule as the bank statement team keeps it. */
public final class LegacyBankStatementRule {
    private String code;
    private String label;
    private final double exposure;
    private final double cost;
    private final List<String> tags;
    private String channel;
    private int version;
    private final double minimum;
    private LegacyBankStatementRuleStatus status;

    public LegacyBankStatementRule(
            String code,
            String label,
            double exposure,
            double cost,
            List<String> tags,
            String channel,
            int version,
            double minimum,
            LegacyBankStatementRuleStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.cost = cost;
        this.tags = tags;
        this.channel = channel;
        this.version = version;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public double getExposure() {
        return exposure;
    }

    public double getCost() {
        return cost;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getMinimum() {
        return minimum;
    }

    public LegacyBankStatementRuleStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyBankStatementRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyBankStatementRuleStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LegacyBankStatementRuleStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == LegacyBankStatementRuleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyBankStatementRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy bank statement rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netExposure() {
        return Math.round((minimum - exposure) * 100.0) / 100.0;
    }

    public LegacyBankStatementRule copy() {
        return new LegacyBankStatementRule(code, label, exposure, cost, tags, channel, version, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
