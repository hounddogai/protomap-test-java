package com.acme.finance.ops.taxopsctl;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.clock.Clocks;
import com.acme.finance.kit.text.Text;
import com.acme.finance.taxops.taxreturn.preference.TaxReturnPreferences;

/** Command taxopsctl runs taxops's jobs against sample data. */
public final class TaxopsCtl {
    private TaxopsCtl() {}

    public static void main(String[] args) {
        Clock clock = Clocks.system();
        Text.normalize(TaxReturnPreferences.newTaxReturnPreference("seed", "Seed").label());
    }
}
