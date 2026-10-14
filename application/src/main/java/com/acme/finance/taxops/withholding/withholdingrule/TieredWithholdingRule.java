package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A tiered withholding rule. Its code is unique within a tenant. */
public final class TieredWithholdingRule {
    private final String code;
    private final String name;
    private final String fiscalPeriod;
    private final String locale;
    private final double interestRate;
    private final int retries;
    private final double taxRate;
    private final List<String> tags;
    private final double fxRate;
    private final boolean active;
    private TieredWithholdingRuleStatus status;

    public TieredWithholdingRule(
            String code,
            String name,
            String fiscalPeriod,
            String locale,
            double interestRate,
            int retries,
            double taxRate,
            List<String> tags,
            double fxRate,
            boolean active,
            TieredWithholdingRuleStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.locale = locale;
        this.interestRate = interestRate;
        this.retries = retries;
        this.taxRate = taxRate;
        this.tags = tags;
        this.fxRate = fxRate;
        this.active = active;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getLocale() {
        return locale;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getRetries() {
        return retries;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getFxRate() {
        return fxRate;
    }

    public boolean isActive() {
        return active;
    }

    public TieredWithholdingRuleStatus getStatus() {
        return status;
    }

    public void setStatus(TieredWithholdingRuleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TieredWithholdingRuleStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredWithholdingRuleStatus.RUNNING;
            }
            case QUEUED -> {
                return next == TieredWithholdingRuleStatus.FAILED;
            }
            case RUNNING -> {
                return next == TieredWithholdingRuleStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredWithholdingRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered withholding rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "tiered withholding rule", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedLoad() {
        return Math.round((interestRate + (double) retries) * 100.0) / 100.0;
    }

    public TieredWithholdingRule copy() {
        return new TieredWithholdingRule(
                code,
                name,
                fiscalPeriod,
                locale,
                interestRate,
                retries,
                taxRate,
                tags,
                fxRate,
                active,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
