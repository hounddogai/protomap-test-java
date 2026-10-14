package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A capped sweep template as the sweep team keeps it. */
public final class CappedSweepTemplate {
    private String code;
    private final String title;
    private double taxRate;
    private final List<String> tags;
    private final int capacity;
    private String externalRef;
    private CappedSweepTemplateStatus status;

    public CappedSweepTemplate(
            String code,
            String title,
            double taxRate,
            List<String> tags,
            int capacity,
            String externalRef,
            CappedSweepTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.taxRate = taxRate;
        this.tags = tags;
        this.capacity = capacity;
        this.externalRef = externalRef;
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

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public CappedSweepTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(CappedSweepTemplateStatus status) {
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

    public boolean canMoveTo(CappedSweepTemplateStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CappedSweepTemplateStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == CappedSweepTemplateStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CappedSweepTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped sweep template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped sweep template", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double weightedVolume() {
        return Math.round(taxRate * (double) capacity * 100.0) / 100.0;
    }

    public CappedSweepTemplate copy() {
        return new CappedSweepTemplate(code, title, taxRate, tags, capacity, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
