package com.acme.finance.taxops.taxlot.entry;

import com.acme.finance.kit.text.Text;

/** The record of a pending tax lot segment and its current status. */
public final class PendingTaxLotSegment {
    private String code;
    private String title;
    private String checksum;
    private String name;
    private final double taxRate;
    private final double exposure;
    private final double principal;
    private final double margin;
    private final String locale;
    private PendingTaxLotSegmentStatus status;

    public PendingTaxLotSegment(
            String code,
            String title,
            String checksum,
            String name,
            double taxRate,
            double exposure,
            double principal,
            double margin,
            String locale,
            PendingTaxLotSegmentStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.name = name;
        this.taxRate = taxRate;
        this.exposure = exposure;
        this.principal = principal;
        this.margin = margin;
        this.locale = locale;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public double getExposure() {
        return exposure;
    }

    public double getPrincipal() {
        return principal;
    }

    public double getMargin() {
        return margin;
    }

    public String getLocale() {
        return locale;
    }

    public PendingTaxLotSegmentStatus getStatus() {
        return status;
    }

    public void setStatus(PendingTaxLotSegmentStatus status) {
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

    public boolean canMoveTo(PendingTaxLotSegmentStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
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

    public void moveTo(PendingTaxLotSegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending tax lot segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveValue() {
        return Math.round(exposure * taxRate * 100.0) / 100.0;
    }

    public PendingTaxLotSegment copy() {
        return new PendingTaxLotSegment(
                code,
                title,
                checksum,
                name,
                taxRate,
                exposure,
                principal,
                margin,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
