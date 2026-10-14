package com.acme.finance.closeops.journal.mapping;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A tiered journal summary as the journal team keeps it. */
public final class TieredJournalSummary {
    private final String code;
    private String title;
    private final String phone;
    private final double principal;
    private final String locale;
    private final String source;
    private double interestRate;
    private final Map<String, String> attributes;
    private final boolean approved;
    private TieredJournalSummaryStatus status;

    public TieredJournalSummary(
            String code,
            String title,
            String phone,
            double principal,
            String locale,
            String source,
            double interestRate,
            Map<String, String> attributes,
            boolean approved,
            TieredJournalSummaryStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.principal = principal;
        this.locale = locale;
        this.source = source;
        this.interestRate = interestRate;
        this.attributes = attributes;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPhone() {
        return phone;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getLocale() {
        return locale;
    }

    public String getSource() {
        return source;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public boolean isApproved() {
        return approved;
    }

    public TieredJournalSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(TieredJournalSummaryStatus status) {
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

    public boolean canMoveTo(TieredJournalSummaryStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == TieredJournalSummaryStatus.PUBLISHED || next == TieredJournalSummaryStatus.RETIRED;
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

    public void moveTo(TieredJournalSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered journal summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered journal summary", code);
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

    public double projectedTotal() {
        return Math.round((principal + interestRate) * 100.0) / 100.0;
    }

    public TieredJournalSummary copy() {
        return new TieredJournalSummary(
                code,
                title,
                phone,
                principal,
                locale,
                source,
                interestRate,
                attributes,
                approved,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
