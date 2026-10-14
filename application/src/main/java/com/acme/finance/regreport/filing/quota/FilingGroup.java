package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.text.Text;
import java.util.List;
import java.util.Map;

/** One filing group, with what the planners need to act on it. */
public final class FilingGroup {
    private String code;
    private final String title;
    private int version;
    private final String ledgerCode;
    private final double margin;
    private final String invoiceRef;
    private final List<String> tags;
    private final Map<String, String> attributes;
    private double maximum;
    private FilingGroupStatus status;

    public FilingGroup(
            String code,
            String title,
            int version,
            String ledgerCode,
            double margin,
            String invoiceRef,
            List<String> tags,
            Map<String, String> attributes,
            double maximum,
            FilingGroupStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.ledgerCode = ledgerCode;
        this.margin = margin;
        this.invoiceRef = invoiceRef;
        this.tags = tags;
        this.attributes = attributes;
        this.maximum = maximum;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getMargin() {
        return margin;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public List<String> getTags() {
        return tags;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public double getMaximum() {
        return maximum;
    }

    public void setMaximum(double maximum) {
        this.maximum = maximum;
    }

    public FilingGroupStatus getStatus() {
        return status;
    }

    public void setStatus(FilingGroupStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(FilingGroupStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == FilingGroupStatus.REJECTED || next == FilingGroupStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == FilingGroupStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == FilingGroupStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(FilingGroupStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("filing group %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "filing group", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double weightedLoad() {
        return Math.round(((double) version + margin) * 100.0) / 100.0;
    }

    public FilingGroup copy() {
        return new FilingGroup(code, title, version, ledgerCode, margin, invoiceRef, tags, attributes, maximum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
