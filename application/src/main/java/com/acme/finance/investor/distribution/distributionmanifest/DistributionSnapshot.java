package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One distribution snapshot, with what the planners need to act on it. */
public final class DistributionSnapshot {
    private String code;
    private String title;
    private final boolean archived;
    private final boolean visible;
    private final int capacity;
    private final List<String> tags;
    private DistributionSnapshotStatus status;

    public DistributionSnapshot(
            String code,
            String title,
            boolean archived,
            boolean visible,
            int capacity,
            List<String> tags,
            DistributionSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.archived = archived;
        this.visible = visible;
        this.capacity = capacity;
        this.tags = tags;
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

    public boolean isArchived() {
        return archived;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getCapacity() {
        return capacity;
    }

    public List<String> getTags() {
        return tags;
    }

    public DistributionSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionSnapshotStatus status) {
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

    public boolean canMoveTo(DistributionSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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
                return next == DistributionSnapshotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DistributionSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return (double) capacity;
    }

    public DistributionSnapshot copy() {
        return new DistributionSnapshot(code, title, archived, visible, capacity, tags, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
