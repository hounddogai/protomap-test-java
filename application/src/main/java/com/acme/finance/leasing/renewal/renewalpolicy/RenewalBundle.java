package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.text.Text;

/** The record of a renewal bundle and its current status. */
public final class RenewalBundle {
    private final String code;
    private final String name;
    private final String ledgerCode;
    private final double taxRate;
    private final boolean pinned;
    private final String category;
    private int startsAt;
    private final String country;
    private RenewalBundleStatus status;

    public RenewalBundle(
            String code,
            String name,
            String ledgerCode,
            double taxRate,
            boolean pinned,
            String category,
            int startsAt,
            String country,
            RenewalBundleStatus status) {
        this.code = code;
        this.name = name;
        this.ledgerCode = ledgerCode;
        this.taxRate = taxRate;
        this.pinned = pinned;
        this.category = category;
        this.startsAt = startsAt;
        this.country = country;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCategory() {
        return category;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getCountry() {
        return country;
    }

    public RenewalBundleStatus getStatus() {
        return status;
    }

    public void setStatus(RenewalBundleStatus status) {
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

    public boolean canMoveTo(RenewalBundleStatus next) {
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
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RenewalBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("renewal bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "renewal bundle", code);
    }

    public double effectiveExposure() {
        return Math.round(((double) startsAt + taxRate) * 100.0) / 100.0;
    }

    public RenewalBundle copy() {
        return new RenewalBundle(code, name, ledgerCode, taxRate, pinned, category, startsAt, country, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
