package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a tiered plan version rule and its current status. */
public final class TieredPlanVersionRule {
    private final String code;
    private final String name;
    private final boolean archived;
    private final List<String> tags;
    private final int windowDays;
    private int batchSize;
    private int revision;
    private String label;
    private String unit;
    private TieredPlanVersionRuleStatus status;

    public TieredPlanVersionRule(
            String code,
            String name,
            boolean archived,
            List<String> tags,
            int windowDays,
            int batchSize,
            int revision,
            String label,
            String unit,
            TieredPlanVersionRuleStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.tags = tags;
        this.windowDays = windowDays;
        this.batchSize = batchSize;
        this.revision = revision;
        this.label = label;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public TieredPlanVersionRuleStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPlanVersionRuleStatus status) {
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

    public boolean canMoveTo(TieredPlanVersionRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredPlanVersionRuleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                return next == TieredPlanVersionRuleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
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

    public void moveTo(TieredPlanVersionRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered plan version rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedExposure() {
        return Math.round(((double) windowDays - (double) revision) * 100.0) / 100.0;
    }

    public TieredPlanVersionRule copy() {
        return new TieredPlanVersionRule(
                code,
                name,
                archived,
                tags,
                windowDays,
                batchSize,
                revision,
                label,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
