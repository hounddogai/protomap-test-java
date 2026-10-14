package com.acme.finance.investor.capitalcall.metric;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One pending capital call override, with what the planners need to act on it. */
public final class PendingCapitalCallOverride {
    private final String code;
    private final String label;
    private final String source;
    private double weight;
    private String name;
    private final String segment;
    private final double fxRate;
    private final List<String> tags;
    private double taxRate;
    private final double floorValue;
    private final String checksum;
    private PendingCapitalCallOverrideStatus status;

    public PendingCapitalCallOverride(
            String code,
            String label,
            String source,
            double weight,
            String name,
            String segment,
            double fxRate,
            List<String> tags,
            double taxRate,
            double floorValue,
            String checksum,
            PendingCapitalCallOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.source = source;
        this.weight = weight;
        this.name = name;
        this.segment = segment;
        this.fxRate = fxRate;
        this.tags = tags;
        this.taxRate = taxRate;
        this.floorValue = floorValue;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSource() {
        return source;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSegment() {
        return segment;
    }

    public double getFxRate() {
        return fxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getChecksum() {
        return checksum;
    }

    public PendingCapitalCallOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PendingCapitalCallOverrideStatus status) {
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

    public boolean canMoveTo(PendingCapitalCallOverrideStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == PendingCapitalCallOverrideStatus.GRANTED || next == PendingCapitalCallOverrideStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == PendingCapitalCallOverrideStatus.EXPIRED;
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

    public void moveTo(PendingCapitalCallOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending capital call override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveValue() {
        return Math.round(floorValue * weight * 100.0) / 100.0;
    }

    public PendingCapitalCallOverride copy() {
        return new PendingCapitalCallOverride(
                code,
                label,
                source,
                weight,
                name,
                segment,
                fxRate,
                tags,
                taxRate,
                floorValue,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
