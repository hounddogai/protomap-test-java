package com.acme.finance.leasing.rightofuse.segment;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One right of use snapshot, with what the planners need to act on it. */
public final class RightOfUseSnapshot {
    private final String code;
    private String name;
    private final List<String> tags;
    private final boolean archived;
    private double threshold;
    private final int retries;
    private final int valueDate;
    private final double score;
    private final double discount;
    private final String summary;
    private RightOfUseSnapshotStatus status;

    public RightOfUseSnapshot(
            String code,
            String name,
            List<String> tags,
            boolean archived,
            double threshold,
            int retries,
            int valueDate,
            double score,
            double discount,
            String summary,
            RightOfUseSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.archived = archived;
        this.threshold = threshold;
        this.retries = retries;
        this.valueDate = valueDate;
        this.score = score;
        this.discount = discount;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public int getRetries() {
        return retries;
    }

    public int getValueDate() {
        return valueDate;
    }

    public double getScore() {
        return score;
    }

    public double getDiscount() {
        return discount;
    }

    public String getSummary() {
        return summary;
    }

    public RightOfUseSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RightOfUseSnapshotStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RightOfUseSnapshotStatus.APPROVED || next == RightOfUseSnapshotStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == RightOfUseSnapshotStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == RightOfUseSnapshotStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RightOfUseSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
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
        return Math.round(((double) valueDate + threshold) * 100.0) / 100.0;
    }

    public RightOfUseSnapshot copy() {
        return new RightOfUseSnapshot(
                code,
                name,
                tags,
                archived,
                threshold,
                retries,
                valueDate,
                score,
                discount,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
