package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.text.Text;

/** A tax return notice as the tax return team keeps it. */
public final class TaxReturnNotice {
    private final String code;
    private String name;
    private final boolean pinned;
    private String description;
    private final String category;
    private int version;
    private final String costCenter;
    private final double rate;
    private final String externalRef;
    private final double taxRate;
    private TaxReturnNoticeStatus status;

    public TaxReturnNotice(
            String code,
            String name,
            boolean pinned,
            String description,
            String category,
            int version,
            String costCenter,
            double rate,
            String externalRef,
            double taxRate,
            TaxReturnNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.pinned = pinned;
        this.description = description;
        this.category = category;
        this.version = version;
        this.costCenter = costCenter;
        this.rate = rate;
        this.externalRef = externalRef;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCategory() {
        return category;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getRate() {
        return rate;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public TaxReturnNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnNoticeStatus status) {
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

    public boolean canMoveTo(TaxReturnNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                return next == TaxReturnNoticeStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == TaxReturnNoticeStatus.RETIRED;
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

    public void moveTo(TaxReturnNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double weightedValue() {
        return Math.round(rate * (double) version * 100.0) / 100.0;
    }

    public TaxReturnNotice copy() {
        return new TaxReturnNotice(
                code,
                name,
                pinned,
                description,
                category,
                version,
                costCenter,
                rate,
                externalRef,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
