package com.acme.finance.closeops.elimination.eliminationledger;

import com.acme.finance.kit.text.Text;

/** A elimination claim as the elimination team keeps it. */
public final class EliminationClaim {
    private String code;
    private final String title;
    private final int durationMinutes;
    private String locale;
    private final int tenorDays;
    private EliminationClaimStatus status;

    public EliminationClaim(
            String code,
            String title,
            int durationMinutes,
            String locale,
            int tenorDays,
            EliminationClaimStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.locale = locale;
        this.tenorDays = tenorDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public EliminationClaimStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationClaimStatus status) {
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

    public boolean canMoveTo(EliminationClaimStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == EliminationClaimStatus.DONE || next == EliminationClaimStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == EliminationClaimStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(EliminationClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double adjustedExposure() {
        return Math.round((double) durationMinutes * (double) tenorDays * 100.0) / 100.0;
    }

    public EliminationClaim copy() {
        return new EliminationClaim(code, title, durationMinutes, locale, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
