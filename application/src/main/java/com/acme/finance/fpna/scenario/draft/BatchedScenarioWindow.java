package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;

/** A batched scenario window. Its code is unique within a tenant. */
public final class BatchedScenarioWindow {
    private final String code;
    private final String label;
    private final String title;
    private final String ownerId;
    private final double weight;
    private final String segment;
    private BatchedScenarioWindowStatus status;

    public BatchedScenarioWindow(
            String code,
            String label,
            String title,
            String ownerId,
            double weight,
            String segment,
            BatchedScenarioWindowStatus status) {
        this.code = code;
        this.label = label;
        this.title = title;
        this.ownerId = ownerId;
        this.weight = weight;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTitle() {
        return title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getWeight() {
        return weight;
    }

    public String getSegment() {
        return segment;
    }

    public BatchedScenarioWindowStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedScenarioWindowStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(BatchedScenarioWindowStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == BatchedScenarioWindowStatus.REOPENED;
            }
            case REOPENED -> {
                return next == BatchedScenarioWindowStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(BatchedScenarioWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched scenario window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return weight;
    }

    public BatchedScenarioWindow copy() {
        return new BatchedScenarioWindow(code, label, title, ownerId, weight, segment, status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
