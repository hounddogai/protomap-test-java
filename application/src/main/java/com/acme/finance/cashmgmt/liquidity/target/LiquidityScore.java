package com.acme.finance.cashmgmt.liquidity.target;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity score and its current status. */
public final class LiquidityScore {
    private final String code;
    private String name;
    private String ownerId;
    private final String title;
    private int sequence;
    private final int attempts;
    private LiquidityScoreStatus status;

    public LiquidityScore(
            String code,
            String name,
            String ownerId,
            String title,
            int sequence,
            int attempts,
            LiquidityScoreStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.title = title;
        this.sequence = sequence;
        this.attempts = attempts;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getTitle() {
        return title;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public int getAttempts() {
        return attempts;
    }

    public LiquidityScoreStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityScoreStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedLoad() {
        return Math.round(((double) attempts - (double) sequence) * 100.0) / 100.0;
    }

    public LiquidityScore copy() {
        return new LiquidityScore(code, name, ownerId, title, sequence, attempts, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
