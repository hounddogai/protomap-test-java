package com.acme.finance.cashmgmt.cashposition.audit;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** The record of a global cash position snapshot and its current status. */
public final class GlobalCashPositionSnapshot {
    private final String code;
    private final String name;
    private final List<String> tags;
    private String counterparty;
    private final boolean archived;
    private double score;
    private GlobalCashPositionSnapshotStatus status;

    public GlobalCashPositionSnapshot(
            String code,
            String name,
            List<String> tags,
            String counterparty,
            boolean archived,
            double score,
            GlobalCashPositionSnapshotStatus status) {
        this.code = code;
        this.name = name;
        this.tags = tags;
        this.counterparty = counterparty;
        this.archived = archived;
        this.score = score;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public void setCounterparty(String counterparty) {
        this.counterparty = counterparty;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public GlobalCashPositionSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalCashPositionSnapshotStatus status) {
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

    public boolean canMoveTo(GlobalCashPositionSnapshotStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == GlobalCashPositionSnapshotStatus.DRAINING || next == GlobalCashPositionSnapshotStatus.STOPPED;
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
                return next == GlobalCashPositionSnapshotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(GlobalCashPositionSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global cash position snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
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
        return score;
    }

    public GlobalCashPositionSnapshot copy() {
        return new GlobalCashPositionSnapshot(code, name, tags, counterparty, archived, score, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
