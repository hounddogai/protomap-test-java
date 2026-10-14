package com.acme.finance.fpna.scenario.mapping;

import com.acme.finance.kit.text.Text;

/** One scenario mapping, with what the planners need to act on it. */
public final class ScenarioMapping {
    private final String code;
    private final String title;
    private final boolean pinned;
    private final int attempts;
    private final int retries;
    private final String counterparty;
    private int expiresAt;
    private ScenarioMappingStatus status;

    public ScenarioMapping(
            String code,
            String title,
            boolean pinned,
            int attempts,
            int retries,
            String counterparty,
            int expiresAt,
            ScenarioMappingStatus status) {
        this.code = code;
        this.title = title;
        this.pinned = pinned;
        this.attempts = attempts;
        this.retries = retries;
        this.counterparty = counterparty;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getRetries() {
        return retries;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public ScenarioMappingStatus getStatus() {
        return status;
    }

    public void setStatus(ScenarioMappingStatus status) {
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

    public boolean canMoveTo(ScenarioMappingStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                return next == ScenarioMappingStatus.FAILED;
            }
            case DONE -> {
                return next == ScenarioMappingStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(ScenarioMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scenario mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "scenario mapping", code);
    }

    public double weightedLoad() {
        return Math.round(((double) attempts + (double) retries) * 100.0) / 100.0;
    }

    public ScenarioMapping copy() {
        return new ScenarioMapping(code, title, pinned, attempts, retries, counterparty, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
