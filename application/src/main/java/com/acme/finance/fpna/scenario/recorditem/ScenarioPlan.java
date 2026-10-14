package com.acme.finance.fpna.scenario.recorditem;

import com.acme.finance.kit.text.Text;

/** A scenario plan. Its code is unique within a tenant. */
public final class ScenarioPlan {
    private final String code;
    private final String name;
    private final String country;
    private int createdAt;
    private final String timezone;
    private final int sequence;
    private final String entityCode;
    private final double minimum;
    private final boolean archived;
    private ScenarioPlanStatus status;

    public ScenarioPlan(
            String code,
            String name,
            String country,
            int createdAt,
            String timezone,
            int sequence,
            String entityCode,
            double minimum,
            boolean archived,
            ScenarioPlanStatus status) {
        this.code = code;
        this.name = name;
        this.country = country;
        this.createdAt = createdAt;
        this.timezone = timezone;
        this.sequence = sequence;
        this.entityCode = entityCode;
        this.minimum = minimum;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getCountry() {
        return country;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getSequence() {
        return sequence;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isArchived() {
        return archived;
    }

    public ScenarioPlanStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioPlanStatus status) {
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

    public boolean canMoveTo(ScenarioPlanStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ScenarioPlanStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioPlanStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario plan %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netVolume() {
        return Math.round(((double) createdAt + (double) sequence) * 100.0) / 100.0;
    }

    public ScenarioPlan copy() {
        return new ScenarioPlan(
                code,
                name,
                country,
                createdAt,
                timezone,
                sequence,
                entityCode,
                minimum,
                archived,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
