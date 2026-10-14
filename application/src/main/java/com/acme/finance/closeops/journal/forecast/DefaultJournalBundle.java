package com.acme.finance.closeops.journal.forecast;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A default journal bundle as the journal team keeps it. */
public final class DefaultJournalBundle {
    private String code;
    private String title;
    private final double interestRate;
    private final boolean archived;
    private double amount;
    private final double budget;
    private final List<String> tags;
    private final String label;
    private final String invoiceRef;
    private DefaultJournalBundleStatus status;

    public DefaultJournalBundle(
            String code,
            String title,
            double interestRate,
            boolean archived,
            double amount,
            double budget,
            List<String> tags,
            String label,
            String invoiceRef,
            DefaultJournalBundleStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.archived = archived;
        this.amount = amount;
        this.budget = budget;
        this.tags = tags;
        this.label = label;
        this.invoiceRef = invoiceRef;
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

    public double getInterestRate() {
        return interestRate;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public double getBudget() {
        return budget;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getLabel() {
        return label;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public DefaultJournalBundleStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultJournalBundleStatus status) {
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

    public boolean canMoveTo(DefaultJournalBundleStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                return next == DefaultJournalBundleStatus.REOPENED || next == DefaultJournalBundleStatus.ARCHIVED;
            }
            case REOPENED -> {
                return next == DefaultJournalBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(DefaultJournalBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default journal bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "default journal bundle", code);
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
        return Math.round((interestRate + amount) * 100.0) / 100.0;
    }

    public DefaultJournalBundle copy() {
        return new DefaultJournalBundle(
                code,
                title,
                interestRate,
                archived,
                amount,
                budget,
                tags,
                label,
                invoiceRef,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
