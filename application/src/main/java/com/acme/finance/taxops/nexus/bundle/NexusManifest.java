package com.acme.finance.taxops.nexus.bundle;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A nexus manifest. Its code is unique within a tenant. */
public final class NexusManifest {
    private final String code;
    private final String name;
    private final boolean archived;
    private int startsAt;
    private final int priority;
    private final int endsAt;
    private final List<String> tags;
    private final int durationMinutes;
    private NexusManifestStatus status;

    public NexusManifest(
            String code,
            String name,
            boolean archived,
            int startsAt,
            int priority,
            int endsAt,
            List<String> tags,
            int durationMinutes,
            NexusManifestStatus status) {
        this.code = code;
        this.name = name;
        this.archived = archived;
        this.startsAt = startsAt;
        this.priority = priority;
        this.endsAt = endsAt;
        this.tags = tags;
        this.durationMinutes = durationMinutes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public int getPriority() {
        return priority;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public NexusManifestStatus getStatus() {
        return status;
    }

    public void setStatus(NexusManifestStatus status) {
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

    public boolean canMoveTo(NexusManifestStatus next) {
        switch (status) {
            case OPEN -> {
                return next == NexusManifestStatus.IN_REVIEW || next == NexusManifestStatus.REOPENED;
            }
            case IN_REVIEW -> {
                return next == NexusManifestStatus.RESOLVED;
            }
            case RESOLVED -> {
                return next == NexusManifestStatus.REOPENED;
            }
            case REOPENED -> {
                return next == NexusManifestStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(NexusManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedValue() {
        return Math.round((double) endsAt * (double) durationMinutes * 100.0) / 100.0;
    }

    public NexusManifest copy() {
        return new NexusManifest(code, name, archived, startsAt, priority, endsAt, tags, durationMinutes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
