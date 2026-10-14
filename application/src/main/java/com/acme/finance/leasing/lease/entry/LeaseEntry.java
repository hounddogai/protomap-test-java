package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.text.Text;

/** A lease entry as the lease team keeps it. */
public final class LeaseEntry {
    private final String code;
    private final String title;
    private int limit;
    private String glAccount;
    private String name;
    private final boolean active;
    private final int batchSize;
    private final String entityCode;
    private final boolean archived;
    private int startsAt;
    private double ratio;
    private LeaseEntryStatus status;

    public LeaseEntry(
            String code,
            String title,
            int limit,
            String glAccount,
            String name,
            boolean active,
            int batchSize,
            String entityCode,
            boolean archived,
            int startsAt,
            double ratio,
            LeaseEntryStatus status) {
        this.code = code;
        this.title = title;
        this.limit = limit;
        this.glAccount = glAccount;
        this.name = name;
        this.active = active;
        this.batchSize = batchSize;
        this.entityCode = entityCode;
        this.archived = archived;
        this.startsAt = startsAt;
        this.ratio = ratio;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isActive() {
        return active;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getEntityCode() {
        return entityCode;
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

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public LeaseEntryStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseEntryStatus status) {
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

    public boolean canMoveTo(LeaseEntryStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LeaseEntryStatus.DONE || next == LeaseEntryStatus.FAILED;
            }
            case RUNNING -> {
                return next == LeaseEntryStatus.DONE || next == LeaseEntryStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LeaseEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "lease entry", code);
    }

    public double adjustedLoad() {
        return Math.round((ratio + (double) batchSize) * 100.0) / 100.0;
    }

    public LeaseEntry copy() {
        return new LeaseEntry(
                code,
                title,
                limit,
                glAccount,
                name,
                active,
                batchSize,
                entityCode,
                archived,
                startsAt,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
