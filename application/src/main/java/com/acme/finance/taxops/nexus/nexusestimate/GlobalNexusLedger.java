package com.acme.finance.taxops.nexus.nexusestimate;

import com.acme.finance.kit.text.Text;

/** A global nexus ledger as the nexus team keeps it. */
public final class GlobalNexusLedger {
    private final String code;
    private String title;
    private final String summary;
    private String costCenter;
    private int expiresAt;
    private final int tenorDays;
    private final String ownerId;
    private final boolean pinned;
    private GlobalNexusLedgerStatus status;

    public GlobalNexusLedger(
            String code,
            String title,
            String summary,
            String costCenter,
            int expiresAt,
            int tenorDays,
            String ownerId,
            boolean pinned,
            GlobalNexusLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.summary = summary;
        this.costCenter = costCenter;
        this.expiresAt = expiresAt;
        this.tenorDays = tenorDays;
        this.ownerId = ownerId;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getSummary() {
        return summary;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public boolean isPinned() {
        return pinned;
    }

    public GlobalNexusLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalNexusLedgerStatus status) {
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

    public boolean canMoveTo(GlobalNexusLedgerStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, FAILED -> {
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
                return next == GlobalNexusLedgerStatus.DONE || next == GlobalNexusLedgerStatus.FAILED;
            }
            case DONE -> {
                return next == GlobalNexusLedgerStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(GlobalNexusLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global nexus ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedValue() {
        return Math.round(((double) expiresAt - (double) tenorDays) * 100.0) / 100.0;
    }

    public GlobalNexusLedger copy() {
        return new GlobalNexusLedger(code, title, summary, costCenter, expiresAt, tenorDays, ownerId, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
