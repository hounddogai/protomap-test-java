package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.text.Text;

/** A tiered consolidation rule as the consolidation team keeps it. */
public final class TieredConsolidationRule {
    private final String code;
    private final String label;
    private final boolean visible;
    private int createdAt;
    private String reviewer;
    private String channel;
    private final String name;
    private final String phone;
    private TieredConsolidationRuleStatus status;

    public TieredConsolidationRule(
            String code,
            String label,
            boolean visible,
            int createdAt,
            String reviewer,
            String channel,
            String name,
            String phone,
            TieredConsolidationRuleStatus status) {
        this.code = code;
        this.label = label;
        this.visible = visible;
        this.createdAt = createdAt;
        this.reviewer = reviewer;
        this.channel = channel;
        this.name = name;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public TieredConsolidationRuleStatus getStatus() {
        return status;
    }

    public void setStatus(TieredConsolidationRuleStatus status) {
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

    public boolean canMoveTo(TieredConsolidationRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredConsolidationRuleStatus.COMPLETED || next == TieredConsolidationRuleStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == TieredConsolidationRuleStatus.IN_PROGRESS;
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

    public void moveTo(TieredConsolidationRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered consolidation rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double measuredValue() {
        return (double) createdAt;
    }

    public TieredConsolidationRule copy() {
        return new TieredConsolidationRule(code, label, visible, createdAt, reviewer, channel, name, phone, status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
