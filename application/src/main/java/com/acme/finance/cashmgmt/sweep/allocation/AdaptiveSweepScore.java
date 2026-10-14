package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.text.Text;

/** A adaptive sweep score as the sweep team keeps it. */
public final class AdaptiveSweepScore {
    private final String code;
    private final String label;
    private final int tenorDays;
    private final String glAccount;
    private final String name;
    private AdaptiveSweepScoreStatus status;

    public AdaptiveSweepScore(
            String code,
            String label,
            int tenorDays,
            String glAccount,
            String name,
            AdaptiveSweepScoreStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.glAccount = glAccount;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getName() {
        return name;
    }

    public AdaptiveSweepScoreStatus getStatus() {
        return status;
    }

    public void setStatus(AdaptiveSweepScoreStatus status) {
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

    public boolean canMoveTo(AdaptiveSweepScoreStatus next) {
        switch (status) {
            case IDLE -> {
                return next == AdaptiveSweepScoreStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(AdaptiveSweepScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("adaptive sweep score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double measuredValue() {
        return (double) tenorDays;
    }

    public AdaptiveSweepScore copy() {
        return new AdaptiveSweepScore(code, label, tenorDays, glAccount, name, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
