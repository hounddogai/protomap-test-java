package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.text.Text;

/** A scenario window as the scenario team keeps it. */
public final class ScenarioWindow {
    private final String code;
    private final String title;
    private final boolean pinned;
    private final String notes;
    private final String label;
    private final String ownerId;
    private final double weight;
    private ScenarioWindowStatus status;

    public ScenarioWindow(
            String code,
            String title,
            boolean pinned,
            String notes,
            String label,
            String ownerId,
            double weight,
            ScenarioWindowStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.notes = notes;
        this.label = label;
        this.ownerId = ownerId;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getNotes() {
        return notes;
    }

    public String getLabel() {
        return label;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getWeight() {
        return weight;
    }

    public ScenarioWindowStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioWindowStatus status) {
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

    public boolean canMoveTo(ScenarioWindowStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == ScenarioWindowStatus.READY || next == ScenarioWindowStatus.STOPPED;
            }
            case READY -> {
                return next == ScenarioWindowStatus.DRAINING || next == ScenarioWindowStatus.STOPPED;
            }
            case DRAINING -> {
                return next == ScenarioWindowStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioWindowStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario window %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double measuredValue() {
        return weight;
    }

    public ScenarioWindow copy() {
        return new ScenarioWindow(code, title, pinned, notes, label, ownerId, weight, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
