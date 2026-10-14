package com.acme.finance.fpna.scenario.schedule;

import com.acme.finance.kit.text.Text;

/** A scenario metric as the scenario team keeps it. */
public final class ScenarioMetric {
    private String code;
    private String title;
    private String ownerId;
    private final boolean active;
    private final boolean pinned;
    private int capacity;
    private ScenarioMetricStatus status;

    public ScenarioMetric(
            String code,
            String title,
            String ownerId,
            boolean active,
            boolean pinned,
            int capacity,
            ScenarioMetricStatus status) {
        this.code = code;
        this.title = title;
        this.ownerId = ownerId;
        this.active = active;
        this.pinned = pinned;
        this.capacity = capacity;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public boolean isActive() {
        return active;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public ScenarioMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScenarioMetricStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScenarioMetricStatus.PUBLISHED || next == ScenarioMetricStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScenarioMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "scenario metric", code);
    }

    public double measuredValue() {
        return (double) capacity;
    }

    public ScenarioMetric copy() {
        return new ScenarioMetric(code, title, ownerId, active, pinned, capacity, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
