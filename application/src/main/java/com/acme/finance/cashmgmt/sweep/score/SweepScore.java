package com.acme.finance.cashmgmt.sweep.score;

import com.acme.finance.kit.text.Text;

/** One sweep score, with what the planners need to act on it. */
public final class SweepScore {
    private final String code;
    private final String name;
    private final String contactEmail;
    private final String glAccount;
    private final String externalRef;
    private final double minimum;
    private final int graceDays;
    private final int sequence;
    private final double fxRate;
    private final int windowDays;
    private SweepScoreStatus status;

    public SweepScore(
            String code,
            String name,
            String contactEmail,
            String glAccount,
            String externalRef,
            double minimum,
            int graceDays,
            int sequence,
            double fxRate,
            int windowDays,
            SweepScoreStatus status) {
        this.code = code;
        this.name = name;
        this.contactEmail = contactEmail;
        this.glAccount = glAccount;
        this.externalRef = externalRef;
        this.minimum = minimum;
        this.graceDays = graceDays;
        this.sequence = sequence;
        this.fxRate = fxRate;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getMinimum() {
        return minimum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getSequence() {
        return sequence;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public SweepScoreStatus getStatus() {
        return status;
    }

    public void setStatus(SweepScoreStatus status) {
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

    public boolean canMoveTo(SweepScoreStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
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

    public void moveTo(SweepScoreStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep score %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double projectedTotal() {
        return Math.round(((double) graceDays + minimum) * 100.0) / 100.0;
    }

    public SweepScore copy() {
        return new SweepScore(
                code,
                name,
                contactEmail,
                glAccount,
                externalRef,
                minimum,
                graceDays,
                sequence,
                fxRate,
                windowDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
