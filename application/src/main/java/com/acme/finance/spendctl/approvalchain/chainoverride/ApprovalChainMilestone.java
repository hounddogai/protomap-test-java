package com.acme.finance.spendctl.approvalchain.chainoverride;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A approval chain milestone as the approval chain team keeps it. */
public final class ApprovalChainMilestone {
    private final String code;
    private final String label;
    private final double cost;
    private final double margin;
    private final String unit;
    private int revision;
    private final double score;
    private final Map<String, String> attributes;
    private ApprovalChainMilestoneStatus status;

    public ApprovalChainMilestone(
            String code,
            String label,
            double cost,
            double margin,
            String unit,
            int revision,
            double score,
            Map<String, String> attributes,
            ApprovalChainMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.cost = cost;
        this.margin = margin;
        this.unit = unit;
        this.revision = revision;
        this.score = score;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getCost() {
        return cost;
    }

    public double getMargin() {
        return margin;
    }

    public String getUnit() {
        return unit;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getScore() {
        return score;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ApprovalChainMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ApprovalChainMilestoneStatus status) {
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

    public boolean canMoveTo(ApprovalChainMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ApprovalChainMilestoneStatus.ACTIVE || next == ApprovalChainMilestoneStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ApprovalChainMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("approval chain milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double weightedExposure() {
        return Math.round((cost - score) * 100.0) / 100.0;
    }

    public ApprovalChainMilestone copy() {
        return new ApprovalChainMilestone(code, label, cost, margin, unit, revision, score, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
