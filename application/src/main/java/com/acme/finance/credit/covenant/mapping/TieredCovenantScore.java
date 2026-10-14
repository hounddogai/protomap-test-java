package com.acme.finance.credit.covenant.mapping;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One tiered covenant score, with what the planners need to act on it. */
public final class TieredCovenantScore {
    private final String code;
    private final String name;
    private final Map<String, String> attributes;
    private final String glAccount;
    private final double fxRate;
    private final double ratio;
    private final boolean pinned;
    private final int sequence;
    private final double principal;
    private final int graceDays;
    private TieredCovenantScoreStatus status;

    public TieredCovenantScore(
            String code,
            String name,
            Map<String, String> attributes,
            String glAccount,
            double fxRate,
            double ratio,
            boolean pinned,
            int sequence,
            double principal,
            int graceDays,
            TieredCovenantScoreStatus status) {
        this.code = code;
        this.name = name;
        this.attributes = attributes;
        this.glAccount = glAccount;
        this.fxRate = fxRate;
        this.ratio = ratio;
        this.pinned = pinned;
        this.sequence = sequence;
        this.principal = principal;
        this.graceDays = graceDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getRatio() {
        return ratio;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getSequence() {
        return sequence;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public TieredCovenantScoreStatus getStatus() {
        return status;
    }

    public void setStatus(TieredCovenantScoreStatus status) {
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

    public boolean canMoveTo(TieredCovenantScoreStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredCovenantScoreStatus.DONE || next == TieredCovenantScoreStatus.FAILED;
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
                return next == TieredCovenantScoreStatus.DONE || next == TieredCovenantScoreStatus.FAILED;
            }
            case DONE -> {
                return next == TieredCovenantScoreStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredCovenantScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered covenant score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedTotal() {
        return Math.round(((double) sequence + principal) * 100.0) / 100.0;
    }

    public TieredCovenantScore copy() {
        return new TieredCovenantScore(
                code,
                name,
                attributes,
                glAccount,
                fxRate,
                ratio,
                pinned,
                sequence,
                principal,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
