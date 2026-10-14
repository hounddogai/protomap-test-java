package com.acme.finance.leasing.remeasurement.allocation;

import com.acme.finance.kit.text.Text;

/** A remeasurement assignment. Its code is unique within a tenant. */
public final class RemeasurementAssignment {
    private String code;
    private String name;
    private final String reviewer;
    private int capacity;
    private final String source;
    private final double score;
    private RemeasurementAssignmentStatus status;

    public RemeasurementAssignment(
            String code,
            String name,
            String reviewer,
            int capacity,
            String source,
            double score,
            RemeasurementAssignmentStatus status) {
        this.code = code;
        this.name = name;
        this.reviewer = reviewer;
        this.capacity = capacity;
        this.source = source;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public String getSource() {
        return source;
    }

    public double getScore() {
        return score;
    }

    public RemeasurementAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(RemeasurementAssignmentStatus status) {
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

    public boolean canMoveTo(RemeasurementAssignmentStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == RemeasurementAssignmentStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(RemeasurementAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("remeasurement assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedTotal() {
        return Math.round((score + (double) capacity) * 100.0) / 100.0;
    }

    public RemeasurementAssignment copy() {
        return new RemeasurementAssignment(code, name, reviewer, capacity, source, score, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
