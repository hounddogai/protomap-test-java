package com.acme.finance.credit.limitbreach.snapshot;

import com.acme.finance.kit.text.Text;

/** A limit breach snapshot. Its code is unique within a tenant. */
public final class LimitBreachSnapshot {
    private final String code;
    private final String title;
    private int createdAt;
    private final double cost;
    private final String phone;
    private final String externalRef;
    private final double margin;
    private final String glAccount;
    private final int sequence;
    private final String summary;
    private LimitBreachSnapshotStatus status;

    public LimitBreachSnapshot(
            String code,
            String title,
            int createdAt,
            double cost,
            String phone,
            String externalRef,
            double margin,
            String glAccount,
            int sequence,
            String summary,
            LimitBreachSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.cost = cost;
        this.phone = phone;
        this.externalRef = externalRef;
        this.margin = margin;
        this.glAccount = glAccount;
        this.sequence = sequence;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getCost() {
        return cost;
    }

    public String getPhone() {
        return phone;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMargin() {
        return margin;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getSequence() {
        return sequence;
    }

    public String getSummary() {
        return summary;
    }

    public LimitBreachSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LimitBreachSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LimitBreachSnapshotStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LimitBreachSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("limit breach snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveVolume() {
        return Math.round((double) sequence * cost * 100.0) / 100.0;
    }

    public LimitBreachSnapshot copy() {
        return new LimitBreachSnapshot(
                code,
                title,
                createdAt,
                cost,
                phone,
                externalRef,
                margin,
                glAccount,
                sequence,
                summary,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
