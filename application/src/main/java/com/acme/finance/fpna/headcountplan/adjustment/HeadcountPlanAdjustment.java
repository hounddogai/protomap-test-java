package com.acme.finance.fpna.headcountplan.adjustment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One headcount plan adjustment, with what the planners need to act on it. */
public final class HeadcountPlanAdjustment {
    private String code;
    private final String title;
    private final boolean archived;
    private final int valueDate;
    private final double taxRate;
    private final double score;
    private final List<String> tags;
    private final String name;
    private HeadcountPlanAdjustmentStatus status;

    public HeadcountPlanAdjustment(
            String code,
            String title,
            boolean archived,
            int valueDate,
            double taxRate,
            double score,
            List<String> tags,
            String name,
            HeadcountPlanAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.valueDate = valueDate;
        this.taxRate = taxRate;
        this.score = score;
        this.tags = tags;
        this.name = name;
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

    public boolean isArchived() {
        return archived;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getScore() {
        return score;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getName() {
        return name;
    }

    public HeadcountPlanAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(HeadcountPlanAdjustmentStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(HeadcountPlanAdjustmentStatus next) {
        switch (status) {
            case IDLE -> {
                return next == HeadcountPlanAdjustmentStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case READY, DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == HeadcountPlanAdjustmentStatus.DRAINING || next == HeadcountPlanAdjustmentStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(HeadcountPlanAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("headcount plan adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedExposure() {
        return Math.round(taxRate * score * 100.0) / 100.0;
    }

    public HeadcountPlanAdjustment copy() {
        return new HeadcountPlanAdjustment(code, title, archived, valueDate, taxRate, score, tags, name, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
