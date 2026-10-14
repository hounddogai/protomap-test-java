package com.acme.finance.revrec.standaloneprice.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One standalone price checkpoint, with what the planners need to act on it. */
public final class StandalonePriceCheckpoint {
    private final String code;
    private String name;
    private int attempts;
    private final Map<String, String> attributes;
    private String contactEmail;
    private int startsAt;
    private String entityCode;
    private int revision;
    private StandalonePriceCheckpointStatus status;

    public StandalonePriceCheckpoint(
            String code,
            String name,
            int attempts,
            Map<String, String> attributes,
            String contactEmail,
            int startsAt,
            String entityCode,
            int revision,
            StandalonePriceCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.attempts = attempts;
        this.attributes = attributes;
        this.contactEmail = contactEmail;
        this.startsAt = startsAt;
        this.entityCode = entityCode;
        this.revision = revision;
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

    public int getAttempts() {
        return attempts;
    }

    public void setAttempts(int attempts) {
        this.attempts = attempts;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public StandalonePriceCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(StandalonePriceCheckpointStatus status) {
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

    public boolean canMoveTo(StandalonePriceCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == StandalonePriceCheckpointStatus.COMPLETED || next == StandalonePriceCheckpointStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                return next == StandalonePriceCheckpointStatus.COMPLETED;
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

    public void moveTo(StandalonePriceCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("standalone price checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double netValue() {
        return Math.round(((double) attempts + (double) startsAt) * 100.0) / 100.0;
    }

    public StandalonePriceCheckpoint copy() {
        return new StandalonePriceCheckpoint(
                code,
                name,
                attempts,
                attributes,
                contactEmail,
                startsAt,
                entityCode,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
