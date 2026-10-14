package com.acme.finance.spendctl.vendorspend.summary;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A capped vendor spend summary as the vendor spend team keeps it. */
public final class CappedVendorSpendSummary {
    private String code;
    private final String name;
    private final double principal;
    private final List<String> tags;
    private String region;
    private CappedVendorSpendSummaryStatus status;

    public CappedVendorSpendSummary(
            String code,
            String name,
            double principal,
            List<String> tags,
            String region,
            CappedVendorSpendSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.principal = principal;
        this.tags = tags;
        this.region = region;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public double getPrincipal() {
        return principal;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public CappedVendorSpendSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(CappedVendorSpendSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedVendorSpendSummaryStatus next) {
        switch (status) {
            case OPEN -> {
                return next == CappedVendorSpendSummaryStatus.IN_REVIEW || next == CappedVendorSpendSummaryStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == CappedVendorSpendSummaryStatus.REOPENED || next == CappedVendorSpendSummaryStatus.ARCHIVED;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedVendorSpendSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped vendor spend summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "capped vendor spend summary", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double measuredValue() {
        return principal;
    }

    public CappedVendorSpendSummary copy() {
        return new CappedVendorSpendSummary(code, name, principal, tags, region, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
