package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One lenient bank statement template, with what the planners need to act on it. */
public final class LenientBankStatementTemplate {
    private final String code;
    private final String title;
    private final String costCenter;
    private final String category;
    private final String segment;
    private final List<String> tags;
    private int revision;
    private final int capacity;
    private final double taxRate;
    private LenientBankStatementTemplateStatus status;

    public LenientBankStatementTemplate(
            String code,
            String title,
            String costCenter,
            String category,
            String segment,
            List<String> tags,
            int revision,
            int capacity,
            double taxRate,
            LenientBankStatementTemplateStatus status) {
        this.code = code;
        this.title = title;
        this.costCenter = costCenter;
        this.category = category;
        this.segment = segment;
        this.tags = tags;
        this.revision = revision;
        this.capacity = capacity;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public String getCategory() {
        return category;
    }

    public String getSegment() {
        return segment;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getCapacity() {
        return capacity;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public LenientBankStatementTemplateStatus getStatus() {
        return status;
    }

    public void setStatus(LenientBankStatementTemplateStatus status) {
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

    public boolean canMoveTo(LenientBankStatementTemplateStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == LenientBankStatementTemplateStatus.COMPLETED;
            }
            case COMPLETED -> {
                return next == LenientBankStatementTemplateStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(LenientBankStatementTemplateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient bank statement template %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveTotal() {
        return Math.round((taxRate - (double) revision) * 100.0) / 100.0;
    }

    public LenientBankStatementTemplate copy() {
        return new LenientBankStatementTemplate(
                code,
                title,
                costCenter,
                category,
                segment,
                tags,
                revision,
                capacity,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
