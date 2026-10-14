package com.acme.finance.fpna.planversion.slot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a batched plan version threshold and its current status. */
public final class BatchedPlanVersionThreshold {
    private final String code;
    private final String label;
    private final List<String> tags;
    private int version;
    private final String category;
    private final boolean visible;
    private final double principal;
    private final double score;
    private BatchedPlanVersionThresholdStatus status;

    public BatchedPlanVersionThreshold(
            String code,
            String label,
            List<String> tags,
            int version,
            String category,
            boolean visible,
            double principal,
            double score,
            BatchedPlanVersionThresholdStatus status) {
        this.code = code;
        this.label = label;
        this.tags = tags;
        this.version = version;
        this.category = category;
        this.visible = visible;
        this.principal = principal;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCategory() {
        return category;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getScore() {
        return score;
    }

    public BatchedPlanVersionThresholdStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedPlanVersionThresholdStatus status) {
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

    public boolean canMoveTo(BatchedPlanVersionThresholdStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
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
                return next == BatchedPlanVersionThresholdStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(BatchedPlanVersionThresholdStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched plan version threshold %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double netTotal() {
        return Math.round((double) version * score * 100.0) / 100.0;
    }

    public BatchedPlanVersionThreshold copy() {
        return new BatchedPlanVersionThreshold(code, label, tags, version, category, visible, principal, score, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
