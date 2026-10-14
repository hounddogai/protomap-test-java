package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import com.acme.finance.kit.text.Text;

/** One strict filing checkpoint, with what the planners need to act on it. */
public final class StrictFilingCheckpoint {
    private String code;
    private String name;
    private String title;
    private final double score;
    private final int windowDays;
    private final String ledgerCode;
    private final String summary;
    private int capacity;
    private final int tenorDays;
    private final String counterparty;
    private StrictFilingCheckpointStatus status;

    public StrictFilingCheckpoint(
            String code,
            String name,
            String title,
            double score,
            int windowDays,
            String ledgerCode,
            String summary,
            int capacity,
            int tenorDays,
            String counterparty,
            StrictFilingCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.title = title;
        this.score = score;
        this.windowDays = windowDays;
        this.ledgerCode = ledgerCode;
        this.summary = summary;
        this.capacity = capacity;
        this.tenorDays = tenorDays;
        this.counterparty = counterparty;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getScore() {
        return score;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getSummary() {
        return summary;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public StrictFilingCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(StrictFilingCheckpointStatus status) {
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

    public boolean canMoveTo(StrictFilingCheckpointStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == StrictFilingCheckpointStatus.REJECTED || next == StrictFilingCheckpointStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == StrictFilingCheckpointStatus.REJECTED;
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

    public void moveTo(StrictFilingCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict filing checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double adjustedLoad() {
        return Math.round(((double) capacity - score) * 100.0) / 100.0;
    }

    public StrictFilingCheckpoint copy() {
        return new StrictFilingCheckpoint(
                code,
                name,
                title,
                score,
                windowDays,
                ledgerCode,
                summary,
                capacity,
                tenorDays,
                counterparty,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
