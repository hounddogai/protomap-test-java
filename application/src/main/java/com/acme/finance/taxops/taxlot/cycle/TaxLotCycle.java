package com.acme.finance.taxops.taxlot.cycle;

import com.acme.finance.kit.text.Text;

/** A tax lot cycle. Its code is unique within a tenant. */
public final class TaxLotCycle {
    private final String code;
    private final String title;
    private final boolean visible;
    private final double ceiling;
    private final double rate;
    private final String phone;
    private final boolean archived;
    private TaxLotCycleStatus status;

    public TaxLotCycle(
            String code,
            String title,
            boolean visible,
            double ceiling,
            double rate,
            String phone,
            boolean archived,
            TaxLotCycleStatus status) {
        this.code = code;
        this.title = title;
        this.visible = visible;
        this.ceiling = ceiling;
        this.rate = rate;
        this.phone = phone;
        this.archived = archived;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getRate() {
        return rate;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isArchived() {
        return archived;
    }

    public TaxLotCycleStatus getStatus() {
        return status;
    }

    public void setStatus(TaxLotCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TaxLotCycleStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == TaxLotCycleStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(TaxLotCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax lot cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tax lot cycle", code);
    }

    public double adjustedLoad() {
        return Math.round((rate - ceiling) * 100.0) / 100.0;
    }

    public TaxLotCycle copy() {
        return new TaxLotCycle(code, title, visible, ceiling, rate, phone, archived, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
