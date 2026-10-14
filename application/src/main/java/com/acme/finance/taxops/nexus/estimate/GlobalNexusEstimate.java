package com.acme.finance.taxops.nexus.estimate;

import com.acme.finance.kit.text.Text;

/** One global nexus estimate, with what the planners need to act on it. */
public final class GlobalNexusEstimate {
    private String code;
    private String title;
    private int endsAt;
    private String name;
    private String region;
    private final boolean visible;
    private final String ownerId;
    private final boolean pinned;
    private final String ledgerCode;
    private final int priority;
    private final double ceiling;
    private GlobalNexusEstimateStatus status;

    public GlobalNexusEstimate(
            String code,
            String title,
            int endsAt,
            String name,
            String region,
            boolean visible,
            String ownerId,
            boolean pinned,
            String ledgerCode,
            int priority,
            double ceiling,
            GlobalNexusEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.endsAt = endsAt;
        this.name = name;
        this.region = region;
        this.visible = visible;
        this.ownerId = ownerId;
        this.pinned = pinned;
        this.ledgerCode = ledgerCode;
        this.priority = priority;
        this.ceiling = ceiling;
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

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getPriority() {
        return priority;
    }

    public double getCeiling() {
        return ceiling;
    }

    public GlobalNexusEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalNexusEstimateStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(GlobalNexusEstimateStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == GlobalNexusEstimateStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(GlobalNexusEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global nexus estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "global nexus estimate", code);
    }

    public double projectedTotal() {
        return Math.round((double) priority * ceiling * 100.0) / 100.0;
    }

    public GlobalNexusEstimate copy() {
        return new GlobalNexusEstimate(
                code,
                title,
                endsAt,
                name,
                region,
                visible,
                ownerId,
                pinned,
                ledgerCode,
                priority,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
