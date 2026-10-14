package com.acme.finance.closeops.elimination.rule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A elimination milestone as the elimination team keeps it. */
public final class EliminationMilestone {
    private final String code;
    private final String name;
    private final int valueDate;
    private final double principal;
    private final double budget;
    private final Map<String, String> attributes;
    private final double exposure;
    private final double minimum;
    private int createdAt;
    private final boolean approved;
    private final String costCenter;
    private EliminationMilestoneStatus status;

    public EliminationMilestone(
            String code,
            String name,
            int valueDate,
            double principal,
            double budget,
            Map<String, String> attributes,
            double exposure,
            double minimum,
            int createdAt,
            boolean approved,
            String costCenter,
            EliminationMilestoneStatus status) {
        this.code = code;
        this.name = name;
        this.valueDate = valueDate;
        this.principal = principal;
        this.budget = budget;
        this.attributes = attributes;
        this.exposure = exposure;
        this.minimum = minimum;
        this.createdAt = createdAt;
        this.approved = approved;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getBudget() {
        return budget;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public EliminationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationMilestoneStatus status) {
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

    public boolean canMoveTo(EliminationMilestoneStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == EliminationMilestoneStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == EliminationMilestoneStatus.CANCELLED;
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
                return next == EliminationMilestoneStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(EliminationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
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

    public double weightedVolume() {
        return Math.round((budget - principal) * 100.0) / 100.0;
    }

    public EliminationMilestone copy() {
        return new EliminationMilestone(
                code,
                name,
                valueDate,
                principal,
                budget,
                attributes,
                exposure,
                minimum,
                createdAt,
                approved,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
