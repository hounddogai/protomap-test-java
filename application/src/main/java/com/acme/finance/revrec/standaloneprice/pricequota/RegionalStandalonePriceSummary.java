package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.kit.text.Text;

/** One regional standalone price summary, with what the planners need to act on it. */
public final class RegionalStandalonePriceSummary {
    private final String code;
    private final String label;
    private final boolean active;
    private final double threshold;
    private final double ratio;
    private final int durationMinutes;
    private final String ledgerCode;
    private final int sequence;
    private int endsAt;
    private final String externalRef;
    private final String title;
    private RegionalStandalonePriceSummaryStatus status;

    public RegionalStandalonePriceSummary(
            String code,
            String label,
            boolean active,
            double threshold,
            double ratio,
            int durationMinutes,
            String ledgerCode,
            int sequence,
            int endsAt,
            String externalRef,
            String title,
            RegionalStandalonePriceSummaryStatus status) {
        this.code = code;
        this.label = label;
        this.active = active;
        this.threshold = threshold;
        this.ratio = ratio;
        this.durationMinutes = durationMinutes;
        this.ledgerCode = ledgerCode;
        this.sequence = sequence;
        this.endsAt = endsAt;
        this.externalRef = externalRef;
        this.title = title;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isActive() {
        return active;
    }

    public double getThreshold() {
        return threshold;
    }

    public double getRatio() {
        return ratio;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getSequence() {
        return sequence;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getTitle() {
        return title;
    }

    public RegionalStandalonePriceSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalStandalonePriceSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RegionalStandalonePriceSummaryStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == RegionalStandalonePriceSummaryStatus.SUSPENDED || next == RegionalStandalonePriceSummaryStatus.CLOSED;
            }
            case PENDING -> {
                return next == RegionalStandalonePriceSummaryStatus.ACTIVE || next == RegionalStandalonePriceSummaryStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RegionalStandalonePriceSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional standalone price summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double netValue() {
        return Math.round(((double) endsAt + threshold) * 100.0) / 100.0;
    }

    public RegionalStandalonePriceSummary copy() {
        return new RegionalStandalonePriceSummary(
                code,
                label,
                active,
                threshold,
                ratio,
                durationMinutes,
                ledgerCode,
                sequence,
                endsAt,
                externalRef,
                title,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
