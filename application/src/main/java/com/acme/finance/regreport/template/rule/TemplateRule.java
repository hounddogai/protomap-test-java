package com.acme.finance.regreport.template.rule;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A template rule as the template team keeps it. */
public final class TemplateRule {
    private final String code;
    private final String name;
    private final String source;
    private final List<String> tags;
    private final double ceiling;
    private final String timezone;
    private final String invoiceRef;
    private TemplateRuleStatus status;

    public TemplateRule(
            String code,
            String name,
            String source,
            List<String> tags,
            double ceiling,
            String timezone,
            String invoiceRef,
            TemplateRuleStatus status) {
        this.code = code;
        this.name = name;
        this.source = source;
        this.tags = tags;
        this.ceiling = ceiling;
        this.timezone = timezone;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getSource() {
        return source;
    }

    public List<String> getTags() {
        return tags;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public TemplateRuleStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateRuleStatus status) {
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

    public boolean canMoveTo(TemplateRuleStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TemplateRuleStatus.IN_PROGRESS || next == TemplateRuleStatus.COMPLETED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TemplateRuleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template rule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "template rule", code);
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
        return ceiling;
    }

    public TemplateRule copy() {
        return new TemplateRule(code, name, source, tags, ceiling, timezone, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
