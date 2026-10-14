package com.acme.finance.fpna.driver.proposal;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a rolling driver tier and its current status. */
public final class RollingDriverTier {
    private final String code;
    private final String title;
    private int startsAt;
    private final String name;
    private final String externalRef;
    private final List<String> tags;
    private final boolean archived;
    private final boolean active;
    private RollingDriverTierStatus status;

    public RollingDriverTier(
            String code,
            String title,
            int startsAt,
            String name,
            String externalRef,
            List<String> tags,
            boolean archived,
            boolean active,
            RollingDriverTierStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.name = name;
        this.externalRef = externalRef;
        this.tags = tags;
        this.archived = archived;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getName() {
        return name;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public boolean isArchived() {
        return archived;
    }

    public boolean isActive() {
        return active;
    }

    public RollingDriverTierStatus getStatus() {
        return status;
    }

    public void setStatus(RollingDriverTierStatus status) {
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

    public boolean canMoveTo(RollingDriverTierStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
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

    public void moveTo(RollingDriverTierStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling driver tier %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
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
        return (double) startsAt;
    }

    public RollingDriverTier copy() {
        return new RollingDriverTier(code, title, startsAt, name, externalRef, tags, archived, active, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
