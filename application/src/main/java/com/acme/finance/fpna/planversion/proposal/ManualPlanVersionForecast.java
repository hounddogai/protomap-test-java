package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a manual plan version forecast and its current status. */
public final class ManualPlanVersionForecast {
    private final String code;
    private String title;
    private final int batchSize;
    private final String channel;
    private String ledgerCode;
    private final double score;
    private final double maximum;
    private int startsAt;
    private final boolean active;
    private ManualPlanVersionForecastStatus status;

    public ManualPlanVersionForecast(
            String code,
            String title,
            int batchSize,
            String channel,
            String ledgerCode,
            double score,
            double maximum,
            int startsAt,
            boolean active,
            ManualPlanVersionForecastStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.channel = channel;
        this.ledgerCode = ledgerCode;
        this.score = score;
        this.maximum = maximum;
        this.startsAt = startsAt;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getChannel() {
        return channel;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getScore() {
        return score;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isActive() {
        return active;
    }

    public ManualPlanVersionForecastStatus getStatus() {
        return status;
    }

    public void setStatus(ManualPlanVersionForecastStatus status) {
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

    public boolean canMoveTo(ManualPlanVersionForecastStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ManualPlanVersionForecastStatus.GRANTED || next == ManualPlanVersionForecastStatus.REVOKED;
            }
            case GRANTED -> {
                return next == ManualPlanVersionForecastStatus.REVOKED || next == ManualPlanVersionForecastStatus.EXPIRED;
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

    public void moveTo(ManualPlanVersionForecastStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual plan version forecast %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveValue() {
        return Math.round(((double) startsAt + score) * 100.0) / 100.0;
    }

    public ManualPlanVersionForecast copy() {
        return new ManualPlanVersionForecast(
                code,
                title,
                batchSize,
                channel,
                ledgerCode,
                score,
                maximum,
                startsAt,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
