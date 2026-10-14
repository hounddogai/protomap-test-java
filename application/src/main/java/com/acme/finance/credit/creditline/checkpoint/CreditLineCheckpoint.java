package com.acme.finance.credit.creditline.checkpoint;

import com.acme.finance.kit.text.Text;

/** A credit line checkpoint. Its code is unique within a tenant. */
public final class CreditLineCheckpoint {
    private final String code;
    private String title;
    private final String region;
    private double amount;
    private final int capacity;
    private String source;
    private final double margin;
    private final double rate;
    private int startsAt;
    private final String costCenter;
    private final String country;
    private CreditLineCheckpointStatus status;

    public CreditLineCheckpoint(
            String code,
            String title,
            String region,
            double amount,
            int capacity,
            String source,
            double margin,
            double rate,
            int startsAt,
            String costCenter,
            String country,
            CreditLineCheckpointStatus status) {
        this.code = code;
        this.title = title;
        this.region = region;
        this.amount = amount;
        this.capacity = capacity;
        this.source = source;
        this.margin = margin;
        this.rate = rate;
        this.startsAt = startsAt;
        this.costCenter = costCenter;
        this.country = country;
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

    public String getRegion() {
        return region;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public double getMargin() {
        return margin;
    }

    public double getRate() {
        return rate;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCountry() {
        return country;
    }

    public CreditLineCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CreditLineCheckpointStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == CreditLineCheckpointStatus.COMPLETED || next == CreditLineCheckpointStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == CreditLineCheckpointStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(CreditLineCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveTotal() {
        return Math.round(rate * margin * 100.0) / 100.0;
    }

    public CreditLineCheckpoint copy() {
        return new CreditLineCheckpoint(
                code,
                title,
                region,
                amount,
                capacity,
                source,
                margin,
                rate,
                startsAt,
                costCenter,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
