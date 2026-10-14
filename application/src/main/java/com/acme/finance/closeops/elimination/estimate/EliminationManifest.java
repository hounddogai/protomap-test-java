package com.acme.finance.closeops.elimination.estimate;

import com.acme.finance.kit.text.Text;

/** The record of a elimination manifest and its current status. */
public final class EliminationManifest {
    private final String code;
    private final String label;
    private int endsAt;
    private final int attempts;
    private final double weight;
    private final int durationMinutes;
    private final double principal;
    private EliminationManifestStatus status;

    public EliminationManifest(
            String code,
            String label,
            int endsAt,
            int attempts,
            double weight,
            int durationMinutes,
            double principal,
            EliminationManifestStatus status) {
        this.code = code;
        this.label = label;
        this.endsAt = endsAt;
        this.attempts = attempts;
        this.weight = weight;
        this.durationMinutes = durationMinutes;
        this.principal = principal;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getWeight() {
        return weight;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getPrincipal() {
        return principal;
    }

    public EliminationManifestStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationManifestStatus status) {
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

    public boolean canMoveTo(EliminationManifestStatus next) {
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
                return next == EliminationManifestStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(EliminationManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double netVolume() {
        return Math.round((double) durationMinutes * (double) endsAt * 100.0) / 100.0;
    }

    public EliminationManifest copy() {
        return new EliminationManifest(code, label, endsAt, attempts, weight, durationMinutes, principal, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
