package com.acme.finance.taxops.taxlot.forecast;

import com.acme.finance.kit.text.Text;

/** One tax lot baseline, with what the planners need to act on it. */
public final class TaxLotBaseline {
    private String code;
    private final String title;
    private double amount;
    private final String summary;
    private final String reviewer;
    private final double margin;
    private int revision;
    private final boolean pinned;
    private TaxLotBaselineStatus status;

    public TaxLotBaseline(
            String code,
            String title,
            double amount,
            String summary,
            String reviewer,
            double margin,
            int revision,
            boolean pinned,
            TaxLotBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.amount = amount;
        this.summary = summary;
        this.reviewer = reviewer;
        this.margin = margin;
        this.revision = revision;
        this.pinned = pinned;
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getSummary() {
        return summary;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMargin() {
        return margin;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isPinned() {
        return pinned;
    }

    public TaxLotBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotBaselineStatus status) {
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

    public boolean canMoveTo(TaxLotBaselineStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == TaxLotBaselineStatus.GRANTED || next == TaxLotBaselineStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == TaxLotBaselineStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "tax lot baseline", code);
    }

    public double weightedExposure() {
        return Math.round((double) revision * amount * 100.0) / 100.0;
    }

    public TaxLotBaseline copy() {
        return new TaxLotBaseline(code, title, amount, summary, reviewer, margin, revision, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
