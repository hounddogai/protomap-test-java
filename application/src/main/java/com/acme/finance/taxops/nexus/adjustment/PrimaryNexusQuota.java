package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.text.Text;

/** The record of a primary nexus quota and its current status. */
public final class PrimaryNexusQuota {
    private final String code;
    private final String name;
    private final boolean approved;
    private final String title;
    private final int retries;
    private final boolean pinned;
    private final String externalRef;
    private int createdAt;
    private final int windowDays;
    private PrimaryNexusQuotaStatus status;

    public PrimaryNexusQuota(
            String code,
            String name,
            boolean approved,
            String title,
            int retries,
            boolean pinned,
            String externalRef,
            int createdAt,
            int windowDays,
            PrimaryNexusQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.approved = approved;
        this.title = title;
        this.retries = retries;
        this.pinned = pinned;
        this.externalRef = externalRef;
        this.createdAt = createdAt;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public PrimaryNexusQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryNexusQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PrimaryNexusQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == PrimaryNexusQuotaStatus.APPROVED || next == PrimaryNexusQuotaStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PrimaryNexusQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary nexus quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round((double) windowDays * (double) createdAt * 100.0) / 100.0;
    }

    public PrimaryNexusQuota copy() {
        return new PrimaryNexusQuota(
                code,
                name,
                approved,
                title,
                retries,
                pinned,
                externalRef,
                createdAt,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
