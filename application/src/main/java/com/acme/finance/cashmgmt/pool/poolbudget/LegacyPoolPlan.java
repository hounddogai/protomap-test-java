package com.acme.finance.cashmgmt.pool.poolbudget;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One legacy pool plan, with what the planners need to act on it. */
public final class LegacyPoolPlan {
    private final String code;
    private final String name;
    private final String entityCode;
    private final double weight;
    private final String ownerId;
    private final Map<String, String> attributes;
    private int revision;
    private final double score;
    private final double floorValue;
    private LegacyPoolPlanStatus status;

    public LegacyPoolPlan(
            String code,
            String name,
            String entityCode,
            double weight,
            String ownerId,
            Map<String, String> attributes,
            int revision,
            double score,
            double floorValue,
            LegacyPoolPlanStatus status) {
        this.code = code;
        this.name = name;
        this.entityCode = entityCode;
        this.weight = weight;
        this.ownerId = ownerId;
        this.attributes = attributes;
        this.revision = revision;
        this.score = score;
        this.floorValue = floorValue;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getWeight() {
        return weight;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public Map<String, String> getAttributes() {
        return attributes;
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

    public double getFloorValue() {
        return floorValue;
    }

    public LegacyPoolPlanStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyPoolPlanStatus status) {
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

    public boolean canMoveTo(LegacyPoolPlanStatus next) {
        switch (status) {
            case NEW -> {
                return next == LegacyPoolPlanStatus.QUEUED;
            }
            case QUEUED -> {
                return next == LegacyPoolPlanStatus.RUNNING || next == LegacyPoolPlanStatus.FAILED;
            }
            case RUNNING -> {
                return next == LegacyPoolPlanStatus.FAILED;
            }
            case DONE -> {
                return next == LegacyPoolPlanStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyPoolPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy pool plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "legacy pool plan", code);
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

    public double weightedTotal() {
        return Math.round(weight * floorValue * 100.0) / 100.0;
    }

    public LegacyPoolPlan copy() {
        return new LegacyPoolPlan(
                code,
                name,
                entityCode,
                weight,
                ownerId,
                attributes,
                revision,
                score,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
