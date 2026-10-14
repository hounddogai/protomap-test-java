package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.text.Text;

/** One pending tax lot draft, with what the planners need to act on it. */
public final class PendingTaxLotDraft {
    private String code;
    private String name;
    private final double score;
    private final double threshold;
    private int startsAt;
    private final String glAccount;
    private int tenorDays;
    private final String label;
    private final double fxRate;
    private final double ratio;
    private PendingTaxLotDraftStatus status;

    public PendingTaxLotDraft(
            String code,
            String name,
            double score,
            double threshold,
            int startsAt,
            String glAccount,
            int tenorDays,
            String label,
            double fxRate,
            double ratio,
            PendingTaxLotDraftStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.threshold = threshold;
        this.startsAt = startsAt;
        this.glAccount = glAccount;
        this.tenorDays = tenorDays;
        this.label = label;
        this.fxRate = fxRate;
        this.ratio = ratio;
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

    public double getScore() {
        return score;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getRatio() {
        return ratio;
    }

    public PendingTaxLotDraftStatus getStatus() {
        return status;
    }

    public void setStatus(PendingTaxLotDraftStatus status) {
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

    public boolean canMoveTo(PendingTaxLotDraftStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == PendingTaxLotDraftStatus.REJECTED || next == PendingTaxLotDraftStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == PendingTaxLotDraftStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(PendingTaxLotDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending tax lot draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, name);
    }

    public double netVolume() {
        return Math.round(fxRate * threshold * 100.0) / 100.0;
    }

    public PendingTaxLotDraft copy() {
        return new PendingTaxLotDraft(
                code,
                name,
                score,
                threshold,
                startsAt,
                glAccount,
                tenorDays,
                label,
                fxRate,
                ratio,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
