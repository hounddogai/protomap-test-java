package com.acme.finance.fpna.scenario.draft;

import com.acme.finance.kit.text.Text;

/** A scenario draft. Its code is unique within a tenant. */
public final class ScenarioDraft {
    private final String code;
    private final String label;
    private final int priority;
    private final String country;
    private final boolean visible;
    private final int retries;
    private String source;
    private final String costCenter;
    private final String summary;
    private final String notes;
    private int startsAt;
    private ScenarioDraftStatus status;

    public ScenarioDraft(
            String code,
            String label,
            int priority,
            String country,
            boolean visible,
            int retries,
            String source,
            String costCenter,
            String summary,
            String notes,
            int startsAt,
            ScenarioDraftStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.country = country;
        this.visible = visible;
        this.retries = retries;
        this.source = source;
        this.costCenter = costCenter;
        this.summary = summary;
        this.notes = notes;
        this.startsAt = startsAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getPriority() {
        return priority;
    }

    public String getCountry() {
        return country;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getRetries() {
        return retries;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getSummary() {
        return summary;
    }

    public String getNotes() {
        return notes;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public ScenarioDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioDraftStatus status) {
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

    public boolean canMoveTo(ScenarioDraftStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == ScenarioDraftStatus.SCHEDULED || next == ScenarioDraftStatus.CANCELLED;
            }
            case SCHEDULED -> {
                return next == ScenarioDraftStatus.IN_PROGRESS || next == ScenarioDraftStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == ScenarioDraftStatus.COMPLETED;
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

    public void moveTo(ScenarioDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedExposure() {
        return Math.round(((double) startsAt + (double) retries) * 100.0) / 100.0;
    }

    public ScenarioDraft copy() {
        return new ScenarioDraft(
                code,
                label,
                priority,
                country,
                visible,
                retries,
                source,
                costCenter,
                summary,
                notes,
                startsAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
