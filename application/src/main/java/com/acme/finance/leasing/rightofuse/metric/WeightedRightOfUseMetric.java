package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.text.Text;

/** One weighted right of use metric, with what the planners need to act on it. */
public final class WeightedRightOfUseMetric {
    private String code;
    private String label;
    private String segment;
    private double score;
    private final int capacity;
    private WeightedRightOfUseMetricStatus status;

    public WeightedRightOfUseMetric(
            String code,
            String label,
            String segment,
            double score,
            int capacity,
            WeightedRightOfUseMetricStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.score = score;
        this.capacity = capacity;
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

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getCapacity() {
        return capacity;
    }

    public WeightedRightOfUseMetricStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedRightOfUseMetricStatus status) {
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

    public boolean canMoveTo(WeightedRightOfUseMetricStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == WeightedRightOfUseMetricStatus.RUNNING || next == WeightedRightOfUseMetricStatus.DONE;
            }
            case RUNNING -> {
                return next == WeightedRightOfUseMetricStatus.FAILED;
            }
            case DONE -> {
                return next == WeightedRightOfUseMetricStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WeightedRightOfUseMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted right of use metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted right of use metric", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) capacity - score) * 100.0) / 100.0;
    }

    public WeightedRightOfUseMetric copy() {
        return new WeightedRightOfUseMetric(code, label, segment, score, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
